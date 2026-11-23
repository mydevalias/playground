class ProductOfNumbers:

    def __init__(self):
        self.queue = []
        self.products = []
        self.prod = 1

    def add(self, num: int) -> None:
        self.queue.append(num)
        if num == 0:
            self.products = []
            self.prod = 1
            return
        self.prod = self.prod * num
        self.products.append(self.prod)

    def getProduct(self, k: int) -> int:
        if k > len(self.products):
            return 0
        prev: int = 1
        if len(self.products) > k:
            prev = self.products[len(self.products) - k - 1]
        return self.prod // prev