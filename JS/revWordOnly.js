function reverseWordOnly(input) {
  let result = '';
  let arr = input.split(' ');

  for (let i = arr.length - 1; i >= 0; i--) {
    result += arr[i] + ' ';
  }

  return result.trim();
}

console.log(reverseWordOnly('Hello World'));
