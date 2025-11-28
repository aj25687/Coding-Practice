// main.js
const rl = require('readline-sync');

const Classic = require('./classic');
const Fortune = require('./fortune');
const Multiplayer = require('./multiplayer');
const American = require('./american');

function main() {
  console.log('\fRoulette Options:\n1) Classic Russian Roulette\n2) Fortune-Style\n3) Multiplayer Russian Roulette\n4) Casino (American) - Style Roulette\n0) Exit');

  while (true) {
    const choice = rl.questionInt('What will you choose? ');
    console.log();

    switch (choice) {
      case 0:
        console.log('Exiting. Goodbye.');
        process.exit(0);
      case 1:
        Classic.play(rl);
        break;
      case 2:
        Fortune.play(rl);
        break;
      case 3:
        Multiplayer.play(rl);
        break;
      case 4:
        American.play(rl);
        break;
      default:
        console.log('Invalid choice. Try again.');
    }
    console.log();
  }
}

main();