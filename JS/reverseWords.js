function reverseWords(input) {
  let arr = input.split(' ');

  let result = '';
  for (let index = 0; index < arr.length; index++) {
    let word = '';
    for (let j = arr[index].length - 1; j >= 0; j--) {
      word = word + arr[index][j];
    }

    result += word + ' ';
  }

  return result.trim();
}

console.log(reverseWords('Hello World'));
