class Bad_AI:
    def __init__(self, list_words):
        self.possiblities = list_words

    def check_word(self, sus_word):
        sus = sus_word
        result = []
        for word in self.possiblities:
            counter = 0
            if len(word) != len(sus):
                continue
            for i in range(len(sus)):
                if sus[i] != word[i]:
                    counter += 1
            if counter == 1:
                result.append(word)

        return result


    

if __name__ == "__main__":
    list_words = ["aaa", "abc", "xyz", "aba", "aaaa"]
    list_sus = ["aaa", "axa", "ab", "xxx", "aaab"]
    my_ai = Bad_AI(list_words)
    for sus_word in list_sus:
        my_answer = my_ai.check_word(sus_word)
        print(my_answer)

    