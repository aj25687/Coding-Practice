// american.js
// Note: uses readline-sync through the main caller (passed in)

function formatBoardAndBets() {
  console.log('(00)[3][6][9][12][15][18][21][24][27][30][33][36]');
  console.log('  X [2][5][8][11][14][17][20][23][26][29][32][35]');
  console.log('( 0)[1][4][7][10][13][16][19][22][25][28][31][34]');
  console.log('    [   1st 12  ][     2nd 12   ][     3rd 12   ]');
  console.log('\nTypes of bets:');
  console.log('\t1:  Straight Bet\t9:Top Line');
  console.log('\t2:  Split Bet\t\t10: Low Bet');
  console.log('\t3:  Street Bet\t\t11: High Bet');
  console.log('\t4:  Line Bet\t\t12: Red/Black Bet');
  console.log('\t5:  Corner Bet\t\t13: Even/Odd Bet');
  console.log('\t6:  Double Street Bet\t14: Dozen Bet');
  console.log('\t7:  Basket Bet\t\t15: Column Bet');
  console.log('\t8:  First Four\t\t16: Snake Bet');
}

function totalFunds(fundsMap) {
  // fundsMap: plain object or Map-like. We'll assume object with numeric keys
  let total = 0;
  for (const key of Object.keys(fundsMap)) {
    const val = fundsMap[key];
    if (typeof val === 'number') total += val;
  }
  return total;
}

function play(rl) {
  console.log('\n--- American-style (Casino) Roulette ---');
  const numPlayers = rl.questionInt('Enter number of players: ');
  const startMoney = rl.questionInt('How much money should everyone start with? ');
  formatBoardAndBets();

  // state
  const balances = {}; // player -> balance
  const betAmounts = {}; // player -> stake
  const betMaps = {}; // player -> { betType: betValueString, ... }

  // initialize
  for (let i = 1; i <= numPlayers; i++) {
    balances[i] = startMoney;
    betAmounts[i] = 0;
    betMaps[i] = {}; // cleared per round
  }

  let rounds = 0;
  do {
    rounds++;
    // clear bets at start of round
    for (let i = 1; i <= numPlayers; i++) {
      betMaps[i] = {};
      betAmounts[i] = 0;
    }

    // collect bets
    for (let i = 1; i <= numPlayers; i++) {
        
      if (balances[i] <= 0) {
        console.log(`Player ${i} is bankrupt; skipping.`);
        continue;
      }
      console.log('----------------');
      let betType = rl.questionInt(
        `What type of bet would player ${i} like to place? (0 skip, 17 show board/bets): `
      );
      if (betType === 0) {
        console.log('Turn Skipped');
        continue;
      }
      if (betType === 17) {
        formatBoardAndBets();
        betType = rl.questionInt(`What type of bet would player ${i} like to place now? `);
      }
      if (betType < 1 || betType > 16) {
        console.log('Invalid bet number; skipping.');
        continue;
      }

      let betResp = rl.question('How much money are you betting? (type "cash" to cash out) ');
      if (betResp.trim().toLowerCase() === 'cash') {
        cashout(rl, i, balances, startMoney);
        continue;
      }
      if(Number(betResp)>balances[i]/2){
        const betCheck = rl.question('This bet is more than half of the money you have. Are you sure? (y/n)');
            if(betCheck.trim().toLowerCase() === 'y'){
                continue;
            }else{
                betResp = rl.question('How much money are you betting? (type "cash" to cash out) ');
                if (betResp.trim().toLowerCase() === 'cash') {
                    cashout(rl, i, balances, startMoney);
                    continue;
                }
            }
      }
      const betAmount = parseInt(betResp, 10);
      if (Number.isNaN(betAmount) || betAmount <= 0) {
        console.log('Invalid amount; turn skipped.');
        continue;
      }
      if (betAmount > balances[i]) {
        console.log('Insufficient funds; turn skipped.');
        continue;
      }

      // deduct stake now
      balances[i] -= betAmount;
      betAmounts[i] = betAmount;

      collectBet(rl, i, betType, betMaps);
    }

    // spin wheel
    const spin = Math.floor(Math.random() * 38); // 0..37 where 37 == 00
    const wheel = spin === 37 ? '00' : String(spin);
    console.log(`\nThe winning number is: ${wheel}`);

    // resolve bets
    for (let i = 1; i <= numPlayers; i++) {
      const bets = betMaps[i];
      if (!bets || Object.keys(bets).length === 0) continue;
      const stake = betAmounts[i] || 0;

      for (const [typeStr, betValue] of Object.entries(bets)) {
        const betType = parseInt(typeStr, 10);
        const numbers = betValue.split(',').map(s => s.trim());
        // helper: treat "37" as 00
        const wheelMatch = wheel === '00' ? '37' : wheel;

        if (betType === 1) { // straight
          if (numbers.includes(wheel) || (wheel === '00' && numbers.includes('37'))) {
            console.log(`Player ${i} wins on a Straight Bet!`);
            balances[i] += 36 * stake; // payout returns stake + 35x win; since we already removed stake, add 36*stake
          } else console.log(`Player ${i} loses on a Straight Bet.`);
        } else if (betType === 2) { // split
          if (numbers.includes(wheel) || (wheel === '00' && numbers.includes('37'))) {
            console.log(`Player ${i} wins on a Split Bet!`);
            balances[i] += 18 * stake;
          } else console.log(`Player ${i} loses on a Split Bet.`);
        } else if (betType === 3) { // street
          if (numbers.includes(wheel)) {
            console.log(`Player ${i} wins on a Street Bet!`);
            balances[i] += 12 * stake;
          } else console.log(`Player ${i} loses on a Street Bet.`);
        } else if (betType === 4) { // line
          if (numbers.includes(wheel)) {
            console.log(`Player ${i} wins on a Line Bet!`);
            balances[i] += 6 * stake;
          } else console.log(`Player ${i} loses on a Line Bet.`);
        } else if (betType === 5) { // corner
          if (numbers.includes(wheel)) {
            console.log(`Player ${i} wins on a Corner Bet!`);
            balances[i] += 9 * stake;
          } else console.log(`Player ${i} loses on a Corner Bet.`);
        } else if (betType === 6) { // double street
          if (numbers.includes(wheel)) {
            console.log(`Player ${i} wins on a Double Street Bet!`);
            balances[i] += 6 * stake;
          } else console.log(`Player ${i} loses on a Double Street Bet.`);
        } else if (betType === 7) { // basket
          if (numbers.includes(wheel) || wheel === '00' && numbers.includes('37')) {
            console.log(`Player ${i} wins on a Basket Bet!`);
            balances[i] += 7 * stake;
          } else console.log(`Player ${i} loses on a Basket Bet.`);
        } else if (betType === 8) { // first four
          if (numbers.includes(wheel)) {
            console.log(`Player ${i} wins on a First Four Bet!`);
            balances[i] += 9 * stake;
          } else console.log(`Player ${i} loses on a First Four Bet.`);
        } else if (betType === 9) { // top line
          if (numbers.includes(wheel) || wheel === '00' && numbers.includes('37')) {
            console.log(`Player ${i} wins on a Top Line Bet!`);
            balances[i] += 7 * stake;
          } else console.log(`Player ${i} loses on a Top Line Bet.`);
        } else if (betType >= 10 && betType <= 15) { // outside bets pay 1:1 (we return stake + stake)
          if (numbers.includes(wheel)) {
            const name = {10:'Low',11:'High',12:'Red/Black',13:'Even/Odd',14:'Dozen',15:'Column'}[betType];
            console.log(`Player ${i} wins on an ${name} Bet!`);
            balances[i] += 2 * stake;
          } else {
            console.log(`Player ${i} loses on an Outside Bet.`);
          }
        } else if (betType === 16) { // snake
          if (numbers.includes(wheel)) {
            console.log(`Player ${i} wins on a Snake Bet!`);
            balances[i] += 12 * stake;
          } else console.log(`Player ${i} loses on a Snake Bet.`);
        }
      }
    }

    // print sorted balances
    console.log(`\n--- Player Balances after Round ${rounds} ---`);
    const sorted = Object.entries(balances).sort((a,b) => b[1] - a[1]);
    for (const [player, bal] of sorted) {
      console.log(`Player ${player}: $${bal.toLocaleString()}`);
    }
    console.log('------------------------\n');

  } while (totalFunds(balances) > 0);

  console.log('Everyone has gone bankrupt!');
}

// helpers for american.js

function collectBet(rl, player, betType, betMaps) {
  // prompts for specific bet inputs and stores as comma-separated string
  const askNumber = (prompt) => {
    const n = rl.questionInt(prompt);
    return String(n);
  };

  const pm = betMaps[player];

  switch (betType) {
    case 1: // straight
      const n = rl.questionInt('What number? Enter 37 for 00: ');
      if (n < 0 || n > 37) {
        console.log('Invalid number - skipped.');
        return;
      }
      pm[betType] = String(n);
      break;
    case 2: // split
      const a = askNumber('Enter first number: ');
      const b = askNumber('Enter second number: ');
      pm[betType] = `${a},${b}`;
      break;
    case 3: // street
      const s = askNumber('Enter smallest number in the row: ');
      pm[betType] = `${s},${Number(s)+1},${Number(s)+2}`;
      break;
    case 4: // line
      const l = askNumber('Enter starting number of the line bet: ');
      pm[betType] = `${l},${Number(l)+1},${Number(l)+2},${Number(l)+3},${Number(l)+4},${Number(l)+5}`;
      break;
    case 5: // corner
      const c = askNumber('Enter top-left number of the square: ');
      pm[betType] = `${c},${Number(c)+1},${Number(c)+3},${Number(c)+4}`;
      break;
    case 6: // double street
      const ds = askNumber('Enter smallest number of the first row: ');
      pm[betType] = `${ds},${Number(ds)+1},${Number(ds)+2},${Number(ds)+3},${Number(ds)+4},${Number(ds)+5}`;
      break;
    case 7: pm[betType] = '0,1,2,3,37'; break; // basket (37 -> 00)
    case 8: pm[betType] = '0,1,2,3'; break;
    case 9: pm[betType] = '0,1,2,3,37'; break;
    case 10: pm[betType] = '1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18'; break;
    case 11: pm[betType] = '19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36'; break;
    case 12:
      {
        const color = rl.question('Red or Black? (r/b): ').toLowerCase();
        if (color === 'r') pm[betType] = '32,19,21,25,34,27,36,30,23,5,16,1,14,9,18,7,12,3';
        else if (color === 'b') pm[betType] = '15,4,2,17,6,13,11,8,10,24,33,20,31,22,29,28,35,26';
        else { console.log('Invalid color; skipped.'); }
      }
      break;
    case 13:
      {
        const p = rl.question('Even or Odd? (e/o): ').toLowerCase();
        if (p === 'e') pm[betType] = '2,4,6,8,10,12,14,16,18,20,22,24,26,28,30,32,34,36';
        else if (p === 'o') pm[betType] = '1,3,5,7,9,11,13,15,17,19,21,23,25,27,29,31,33,35';
        else console.log('Invalid choice; skipped.');
      }
      break;
    case 14:
      {
        const d = rl.questionInt('Choose Dozen: 1 (1-12), 2 (13-24), 3 (25-36): ');
        if (d === 1) pm[betType] = '1,2,3,4,5,6,7,8,9,10,11,12';
        else if (d === 2) pm[betType] = '13,14,15,16,17,18,19,20,21,22,23,24';
        else if (d === 3) pm[betType] = '25,26,27,28,29,30,31,32,33,34,35,36';
        else console.log('Invalid dozen; skipped.');
      }
      break;
    case 15:
      {
        const col = rl.questionInt('Choose Column: 1, 2, or 3: ');
        if (col === 1) pm[betType] = '1,4,7,10,13,16,19,22,25,28,31,34';
        else if (col === 2) pm[betType] = '2,5,8,11,14,17,20,23,26,29,32,35';
        else if (col === 3) pm[betType] = '3,6,9,12,15,18,21,24,27,30,33,36';
        else console.log('Invalid column; skipped.');
      }
      break;
    case 16:
      pm[betType] = '1,5,9,12,14,16,19,23,27,30,32,34';
      break;
    default:
      console.log('Invalid bet type; skipped.');
  }

  console.log('Turn Complete');
}

function cashout(rl, playerNumber, balances, startMoney) {
  const currentBalance = balances[playerNumber] ?? 0;
  const profit = currentBalance - startMoney;
  console.log(`Are you sure you want to cash out? You have $${currentBalance} currently in your balance.`);
  const ans = rl.question('Confirm (yes/no): ');
  if (ans.trim().toLowerCase() === 'yes') {
    console.log(`You cashed out with $${currentBalance} and made $${profit}.`);
    // set player to 0 to remove them from future betting (simulate leaving table)
    balances[playerNumber] = 0;
  } else {
    console.log('Cashout cancelled.');
  }
}

module.exports = { play };