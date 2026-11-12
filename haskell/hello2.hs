import Language.Haskell.TH (Lit(IntegerL), bang)
--f 5 = [2,3,4,5,6]
f :: Integer -> [Integer]
f x = let uptox = [1..x]
          f x = x + 1 in
    map (\x -> x+1) uptox

    -- if method is geting really big let just substitutes it

atob :: Integer -> Integer -> [Integer]
atob a b 
    |a>b = []
    |otherwise = a:atob (a+1) b

-- filter takes in a boolean fuction and list 
-- returns a list of all items that pass the funtion

myfilter :: (a -> Bool) -> [a] -> [a]
myfilter f [] = []
myfilter f (x:xs) = if f x then x : myfilter f xs  else myfilter f xs

mymap :: (a -> b) -> [a] -> [b]
mymap _[] = []
mymap f(x:xs) = f x : mymap f xs