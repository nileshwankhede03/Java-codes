function firstNonRepeating(input) {
  let map = new Map();

  for (let char of input) {
    map.set(char, (map.get(char) || 0) + 1);
  }

  for (let ch of input) {
    if (map.get(ch) === 1) return ch;
  }
}

console.log(firstNonRepeating('swiss'));
