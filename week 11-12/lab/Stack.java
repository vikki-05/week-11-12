class Stack:
    def _init_(self):
        self.stack = []
    def push(self, item):
        self.stack.append(item)
        print(f"Pushed: {item}")
    def pop(self):
        if not self.isEmpty():
            removed = self.stack.pop()
            print(f"Popped: {removed}")
        else:
            print("Stack is Empty!")
    def peek(self):
        if not self.isEmpty():
            print("Top Element:", self.stack[-1])
        else:
            print("Stack is Empty!")
    def isEmpty(self):
        return len(self.stack) == 0
    def display(self):
        print("Stack:", self.stack)

s = Stack()
s.push(10)
s.push(20)
s.push(30)
s.display()

s.peek()
s.pop()
s.display()
s.pop()
s.pop()
s.pop()