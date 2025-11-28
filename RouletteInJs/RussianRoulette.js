// classic.js
const Random = () => Math.random();

function play(rl) {
  console.log('\n--- Classic Russian Roulette ---');
  const resp = rl.question('Spin the Roulette Wheel? (y/n) ');
  if (resp.toLowerCase() !== 'y') {
    console.log("You're such a loser. Take some risks and go kys!");
    return;
  }

  const patterns = ['000001', '00001', '0001', '001', '01']; // increasingly dangerous
  // first round explicitly 1/6:
  let outcome = patterns[0].charAt(Math.floor(Random() * patterns[0].length));
  if (outcome === '1') {
    console.log('YOU ARE DEAD!!!');
    return;
  }

  // subsequent rounds (1/5, 1/4, 1/3, 1/2)
  for (let i = 1; i < patterns.length; i++) {
    const again = rl.question('Still alive! Spin again? (y/n) ');
    if (again.toLowerCase() !== 'y') {
      console.log("You're such a loser. Take some risks and go kys!");
      return;
    }
    console.log('Spinning...\nFIRE!');
    outcome = patterns[i].charAt(Math.floor(Random() * patterns[i].length));
    if (outcome === '1') {
      console.log('YOU ARE DEAD!!!');
      return;
    }
  }

  // final risky spin
  const again = rl.question('Still alive! If you spin again you will die for sure. Spin again? (y/n) ');
  if (again.toLowerCase() !== 'y') {
    console.log("You're such a loser. Take some risks and go kys!");
    return;
  }
  console.log('Wow! You really do want to die!');
  const lastChance = Math.floor(Random() * 500);
  if (lastChance === 1) {
    console.log('GUN MALFUNCTIONED! You are STILL ALIVE! (1/500 chance)');
    const guess = rl.question('Guess passcode: ');
    if (guess.toLowerCase() === 'popcorn') {
      console.log('You guessed right! The secret message is....');
      // small pause-ish behavior: require pressing enter a few times to mimic original
      for (let i = 0; i < 5; i++) rl.question('');
      console.log('Cat boy likes to run!');
    } else {
      console.log('You were wrong, sorry.');
    }
  } else {
    console.log('YOU ARE DEAD!!!');
  }
}

module.exports = { play };