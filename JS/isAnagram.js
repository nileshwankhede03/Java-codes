function isAnagram(str1 , str2){
    if(str1.length !== str2.length) return false;

    let bitmap = new Array(256).fill(0);

    for(let i = 0; i < str1.length;i++){
        let index = str1.charCodeAt(i);
        bitmap[index]++;
    }

    for (let j = 0; j < str2.length; j++) {
        let index = str2.charCodeAt(j);
        bitmap[index]--;

        if(bitmap[index] < 0){
            return false;
        }
    }
    return true;
}

console.log(isAnagram("listen", "silent")); // true
