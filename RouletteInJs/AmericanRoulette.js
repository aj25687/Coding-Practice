// American Roulette rewrite in JavaScript (Node.js)

const readline = require("readline");

function ask(question) {
    return new Promise(resolve => rl.question(question, answer => resolve(answer)));
}

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

let playerBalances = {};
let playerBetAmount = {};
let playerBetMap = {};
let numPlayers = 0;

async function BettingRoulette() {

    numPlayers = parseInt(await ask("Enter number of players: "));
    let startMoney = parseInt(await ask("How much money should everyone start with? "));

    printBoardAndBet();
    initializePlayers(startMoney);

    let rounds = 0;

    while (totalFunds() > 0) {
        rounds++;

        // reset bets
        for (let i = 1; i <= numPlayers; i++) {
            playerBetMap[i] = {};
            playerBetAmount[i] = 0;
        }

        // betting loop
        for (let i = 1; i <= numPlayers; i++) {
            let betType = await ask(
                `----------------\nWhat type of bet would player ${i} like to place?\nEnter 0 to skip turn and 17 to view the board: `
            );
            betType = betType.trim();

            if (betType === "0") {
                console.log("Turn Skipped");
                continue;
            }

            betType = parseInt(betType);

            if (betType === 17) {
                printBoardAndBet();
                betType = parseInt(await ask("Enter bet type: "));
            }

            if (betType < 1 || betType > 16) {
                console.log("Invalid bet.");
                continue;
            }

            let betInput = await ask(`How much money are you betting? Enter "cash" to cash out: `);

            if (betInput.toLowerCase() === "cash") {
                await Cashout(i, startMoney);
                continue;
            }

            let betAmount = parseInt(betInput);
            await typeOfBet(betType, i, betAmount);
        }

        console.log("");
        await betResult();

        console.log(`\n--- Player Balances after Round ${rounds} ---`);
        let sorted = Object.entries(playerBalances)
            .sort((a, b) => b[1] - a[1]);

        sorted.forEach(([player, money]) => {
            console.log(`Player ${player}: $${money}`);
        });

        console.log("------------------------\n");
    }

    console.log("Everyone is bankrupt!");
    rl.close();
}

// ------------------------------
// INIT
// ------------------------------

function initializePlayers(startMoney) {
    for (let i = 1; i <= numPlayers; i++) {
        playerBalances[i] = startMoney;
        playerBetAmount[i] = 0;
        playerBetMap[i] = {};
    }
}

// ------------------------------
// CASHOUT
// ------------------------------

async function Cashout(playerNumber, startMoney) {
    let current = playerBalances[playerNumber];
    let profit = current - startMoney;

    let ans = await ask(
        `Are you sure you want to cashout? You have $${current} currently. (yes/no): `
    );

    if (ans.toLowerCase() === "yes") {
        console.log(`You cashed out with $${current} and made $${profit}`);
        playerBalances[playerNumber] = 0;
    }
}

// ------------------------------
// BOARD
// ------------------------------

function printBoardAndBet() {
    console.log(`(00)[3][6][9][12][15][18][21][24][27][30][33][36]`);
    console.log(`  X [2][5][8][11][14][17][20][23][26][29][32][35]`);
    console.log(`( 0)[1][4][7][10][13][16][19][22][25][28][31][34]`);
    console.log("    [   1st 12 ][   2nd 12 ][   3rd 12 ]");
    console.log(`
Types of bets:
1: Straight      9: Top Line
2: Split        10: Low
3: Street       11: High
4: Line         12: Red/Black
5: Corner       13: Even/Odd
6: Double St    14: Dozen
7: Basket       15: Column
8: First Four   16: Snake`);
}

// ------------------------------
// BET TOTAL
// ------------------------------

function totalFunds() {
    return Object.values(playerBalances).reduce((a, b) => a + b, 0);
}

// ------------------------------
// BET EVALUATION
// ------------------------------

async function betResult() {
    let roll = Math.floor(Math.random() * 38);
    let wheel = roll === 37 ? "00" : String(roll);

    console.log("The winning number is: " + wheel);

    for (let i = 1; i <= numPlayers; i++) {
        let bets = playerBetMap[i];
        let stake = playerBetAmount[i];

        for (let [type, val] of Object.entries(bets)) {
            type = parseInt(type);
            let nums = val.split(",");

            let hit = nums.includes(wheel) || (wheel === "00" && nums.includes("37"));

            // payouts identical to Java
            let payout = 0;

            if (type === 1) payout = 36;
            else if (type === 2) payout = 18;
            else if (type === 3) payout = 12;
            else if (type === 4) payout = 6;
            else if (type === 5) payout = 9;
            else if (type === 6) payout = 6;
            else if (type === 7) payout = 7;
            else if (type === 8) payout = 9;
            else if (type === 9) payout = 7;
            else if (type >= 10 && type <= 15) payout = 2;
            else if (type === 16) payout = 12;

            if (hit) {
                console.log(`Player ${i} wins on bet type ${type}!`);
                playerBalances[i] += payout * stake;
            } else {
                console.log(`Player ${i} loses bet type ${type}.`);
            }
        }
    }
}

// ------------------------------
// TYPE OF BET
// ------------------------------

async function typeOfBet(betType, player, betAmount) {
    if (betAmount > playerBalances[player]) {
        console.log("Insufficient funds.");
        return;
    }

    playerBalances[player] -= betAmount;
    playerBetAmount[player] = betAmount;
    let bets = playerBetMap[player];

    function askNum(msg) {
        return ask(msg).then(n => parseInt(n));
    }

    let num1, num2;

    switch (betType) {
        case 1: // straight
            num1 = await askNum("What number? Enter 37 for 00: ");
            if (num1 < 0 || num1 > 37) return console.log("Invalid");
            bets[1] = String(num1);
            break;

        case 2: // split
            num1 = await askNum("First number: ");
            num2 = await askNum("Second number: ");
            if (Math.abs(num1 - num2) === 1 || Math.abs(num1 - num2) === 3)
                bets[2] = `${num1},${num2}`;
            else console.log("Invalid Split");
            break;

        case 3:
            num1 = await askNum("Smallest number of street: ");
            bets[3] = `${num1},${num1 + 1},${num1 + 2}`;
            break;

        case 4:
            num1 = await askNum("Starting line number: ");
            bets[4] = `${num1},${num1+1},${num1+2},${num1+3},${num1+4},${num1+5}`;
            break;

        case 5:
            num1 = await askNum("Corner top-left: ");
            bets[5] = `${num1},${num1+1},${num1+3},${num1+4}`;
            break;

        case 6:
            num1 = await askNum("Smallest num: ");
            bets[6] = `${num1},${num1+1},${num1+2},${num1+3},${num1+4},${num1+5}`;
            break;

        case 7:
            bets[7] = "0,1,2,3,37";
            break;

        case 8:
            bets[8] = "0,1,2,3";
            break;

        case 9:
            bets[9] = "0,1,2,3,37";
            break;

        case 10:
            bets[10] = Array.from({ length: 18 }, (_, i) => i + 1).join(",");
            break;

        case 11:
            bets[11] = Array.from({ length: 18 }, (_, i) => i + 19).join(",");
            break;

        case 12:
            let col = (await ask("Red or Black? (r/b): ")).trim();
            bets[12] = col === "r"
                ? "32,19,21,25,34,27,36,30,23,5,16,1,14,9,18,7,12,3"
                : "15,4,2,17,6,13,11,8,10,24,33,20,31,22,29,28,35,26";
            break;

        case 13:
            let eo = (await ask("Even or Odd? (e/o): ")).trim();
            bets[13] = eo === "e"
                ? Array.from({ length: 18 }, (_, i) => (i+1)*2).join(",")
                : Array.from({ length: 18 }, (_, i) => (i*2+1)).join(",");
            break;

        case 14:
            let dozen = parseInt(await ask("Dozen (1-3): "));
            if (dozen === 1)
                bets[14] = Array.from({ length: 12 }, (_, i) => i + 1).join(",");
            else if (dozen === 2)
                bets[14] = Array.from({ length: 12 }, (_, i) => i + 13).join(",");
            else
                bets[14] = Array.from({ length: 12 }, (_, i) => i + 25).join(",");
            break;

        case 15:
            let colBet = parseInt(await ask("Column (1-3): "));
            if (colBet === 1)
                bets[15] = "1,4,7,10,13,16,19,22,25,28,31,34";
            else if (colBet === 2)
                bets[15] = "2,5,8,11,14,17,20,23,26,29,32,35";
            else
                bets[15] = "3,6,9,12,15,18,21,24,27,30,33,36";
            break;

        case 16:
            bets[16] = "1,5,9,12,14,16,19,23,27,30,32,34";
            break;
    }

    console.log("Valid bet. Turn complete.");
}