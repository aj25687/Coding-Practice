// fortune.js
const Random = () => Math.floor(Math.random() * 1000000) / 1000000; // used only as randomness source

function play(rl) {
  console.log('\n--- Fortune-Style ---');
  const userNumber = rl.questionInt('Pick a random number: ');
  const isOdd = Math.abs(userNumber) % 2;
  const higherDeath = Math.floor(Math.random() * 2); // 0 or 1

  const choice = rl.questionInt('Choose a color: Red(1), Yellow(2), Blue(3), Purple(4): ');
  const isDead = Math.floor(Math.random() * 4) + 1;

  if (isDead === choice) {
    console.log('YOU ARE DEAD!');
    return;
  }

  if (isOdd === higherDeath) {
    const shape = rl.questionInt('Choose a shape: Square(1) or Circle(2): ');
    const shapeDeath = Math.floor(Math.random() * 2) + 1;
    if (shapeDeath === shape) console.log('YOU ARE DEAD!');
    else console.log('Still Alive!');
  } else {
    const shape = rl.questionInt('Choose a shape: Square(1), Circle(2), Triangle(3), Rhombus(4): ');
    const shapeDeath = Math.floor(Math.random() * 4) + 1;
    if (shapeDeath === shape) console.log('YOU ARE DEAD!');
    else console.log('Still Alive!');
  }
}

module.exports = { play };