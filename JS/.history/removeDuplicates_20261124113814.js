function removeDuplicates(arr) {
  let result = [];
  let map = new Map();

  for (let i = 0; i < arr.length; i++) {
    if (!map.has(arr[i])) {
      map.set(arr[i], true);
      result.push(arr[i]);
    }
  }

  return result;
}
console.log(removeDuplicates([1, 2, 2, 3, 4, 3, 5]));
// [ 1, 2, 3, 4, 5 ]