function flatArray(input) {
  let result = [];

  for (let i = 0; i < input.length; i++) {
    if (Array.isArray(input[i])) {
      result = result.concat(flatArray(input[i]));
    } else {
      result.push(input[i]);
    }
  }

  return result;
}

console.log(flatArray([1, [2, [3, 4]], 5]));
// [ 1, 2, 3, 4, 5 ]
