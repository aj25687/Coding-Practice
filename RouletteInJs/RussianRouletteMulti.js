// multiplayer.js
function play(rl) {
  console.log('\n--- Multiplayer Russian Roulette ---');
  const playersCount = rl.questionInt('How many people are playing? ');
  const players = playersCount;
  const dead = new Set();

  const chances = ['000001', '00001', '0001', '001', '01']; // rounds 1..5 with shrinking safe length

  for (let round = 0; round < chances.length; round++) {
    console.log(`\nChance of death: 1 of ${6 - round}`);
    const pattern = chances[round];
    for (let p = 1; p <= players; p++) {
      if (dead.has(p)) continue;
      rl.question(`Start round ${round + 1} for player ${p} ? (press Enter)`);
      console.log(`Player ${p} : Spinning...`);
      const pick = pattern.charAt(Math.floor(Math.random() * pattern.length));
      if (pick === '1') {
        console.log(`Player ${p} is dead. Moving on.`);
        dead.add(p);
      } else {
        console.log(`Player ${p} is still alive. Moving on.`);
      }
    }
  }

  // final forced round: chance 1 of 1 but tiny malfunction chance (simulate)
  console.log('\nChance of death: 1 of 1.');
  for (let p = 1; p <= players; p++) {
    if (dead.has(p)) {
      console.log(`Player ${p} is dead.`);
      continue;
    }
    rl.question(`Start final round for player ${p} ? (press Enter)`);
    console.log(`Player ${p} : Spinning...`);
    const isDead = Math.floor(Math.random() * 100); // tiny malfunction chance -> say still alive except rare case
    if (isDead === 1) {
      console.log(`Player ${p} is dead. Moving on.`);
      dead.add(p);
    } else {
      console.log(`GUN MALFUNCTIONED! Player ${p} is still alive. CONGRATS!`);
    }
  }
}

module.exports = { play };