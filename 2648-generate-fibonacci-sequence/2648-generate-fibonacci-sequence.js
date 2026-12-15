/**
 * @return {Generator<number>}
 */
var fibGenerator = function*() {  // * is a genrater which use to genrate a value one by one...
    let a=0;
    let b=1;
    while(true){
        yield a;   // yield ekk baar me eek eek value return karta rahega...........
        let sum =a+b;
        a=b;
        b=sum;
    }

};

/**
 * const gen = fibGenerator();
 * gen.next().value; // 0
 * gen.next().value; // 1
 */