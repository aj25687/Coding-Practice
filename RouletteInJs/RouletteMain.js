// main.js
import rl, { questionInt } from 'readline-sync';

import { play } from './RussianRoulette.js';
import { play as _play } from './FortuneRoulette.js';
import { play as __play } from './RussianRouletteMulti.js';
import { play as ___play } from './AmericanRoulette.js';

function main() {
  console.log('\fRoulette Options:\n1) Classic Russian Roulette\n2) Fortune-Style\n3) Multiplayer Russian Roulette\n4) Casino (American) - Style Roulette\n0) Exit');

  while (true) {
    const choice = questionInt('What will you choose? ');
    console.log();

    switch (choice) {
      case 0:
        console.log('Exiting. Goodbye.');
        process.exit(0);
      case 1:
        play(rl);
        break;
      case 2:
        _play(rl);
        break;
      case 3:
        __play(rl);
        break;
      case 4:
        ___play(rl);
        break;
      default:
        console.log('Invalid choice. Try again.');
    }
    console.log();
  }
}

main();