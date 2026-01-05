(define SQUARE 
  (lambda (x) (* x x)))


(define CUBE  
  (lambda (x) (* x (* x x))))


(define ADD 
  (lambda (a b) (+ a b)))


(define ADD_SQUARE 
  (lambda (a b) (ADD (SQUARE a) (SQUARE b))))


(define EVEN 
  (lambda (x) (eq (mod x 2) 0)))


(define ODD 
  (lambda (x) (eq (mod x 2) 1)))


(define XOR
  (lambda (a b)
    (or (and a (not b))
        (and (not a) b))))


(define FACT
  (lambda (n)
    (if (eq n 0)
        1
        (* n (FACT (- n 1))))))


(define POW
  (lambda (base exp)
    (if (eq exp 0)
        1
        (* base (POW base (- exp 1))))))


(define FAST_POW
  (lambda (base exp)
    (if (eq exp 0)
        1
        (if (EVEN exp)
            (let ((half (FAST_POW base (/ exp 2))))
              (* half half))
            (* base (FAST_POW base (- exp 1)))))))


(define PGCD
  (lambda (a b)
    (if (eq b 0)
        a
        (PGCD b (mod a b)))))


(define IS_DIVISIBLE
  (lambda (n x) (eq (mod n x) 0)))


(define HAS_DIVISOR
  (lambda (n x)
    (if (> (SQUARE x) n)
        false
        (if (IS_DIVISIBLE n x)
            true
            (HAS_DIVISOR n (+ x 1))))))


  (define IS_PRIME
  (lambda (n)
    (if (<= n 1)
        false
        (not (HAS_DIVISOR n 2)))))