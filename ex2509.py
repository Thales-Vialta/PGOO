class Produto: 
    def __init__(self,nome,preco):
        self.nome = nome
        self.preco = preco

class Venda: 
    def __init__(self):
        self.lista_produto = []
        self.qtd = 0
        self.total = 0.0
    #inserir produto 
    def inserirProdu(self,Produto): 
        self.lista_produto.append(Produto)
        self.qtd += 1
        self.total += Produto.preco
        return self.total       
def main(): 
    prod1 = Produto("garfo",2.8) 
    vend1 = Venda()
    print(vend1.inserirProdu(prod1))
    return 0
main()