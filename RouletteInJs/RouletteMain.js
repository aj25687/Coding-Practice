import { play as russian } from './RussianRoulette.js';
import { play as fortune } from './FortuneRoulette.js';
import { play as multi } from './RussianRouletteMulti.js';
import { play as american } from './AmericanRoulette.js';
import { questionInt } from 'readline-sync';

function main() {
  console.log('\fRoulette Options:\n1) Classic Russian Roulette\n2) Fortune-Style\n3) Multiplayer Russian Roulette\n4) Casino (American) - Style Roulette\n0) Exit');

  while (true) {
    const choice = questionInt('What will you choose? ');
    console.log();

    switch (choice) {
      case 0: console.log('Exiting. Goodbye.'); process.exit(0);
      case 1: russian(); break;
      case 2: fortune(); break;
      case 3: multi(); break;
      case 4: american(); break;
      default: console.log('Invalid choice. Try again.');
    }
    console.log();
  }
}

main();