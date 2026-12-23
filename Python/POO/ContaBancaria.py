class ContaBancaria:
    """
        id -> Inteiro
        Titular -> String
        Saldo -> Float
        
        A classe serve para criar uma conta bancária.
    """
    def __init__(self, id, titular, saldo = 0):
        self.id = id
        self.titular = titular
        self.saldo = saldo
        print(f"Conta {self.id} criada com sucesso.")

    def __str__(self):
       return f"A conta {self.id} do titular {self.titular} possui R$ {self.saldo:,.2f}"
    
    def depositar(self, valor):
        self.saldo += valor
        print(f"\033[32mDeposito na conta {self.id} de R$ {valor:,.2f} concluido.\033[m")
            
    def sacar(self, valor:float):
        try:
            if valor > self.saldo:
                print(f"Saque de R$ {self.saldo:,.2f} na conta {self.id} \033[31mNEGADO\033[m. SALDO INSUFICIENTE")
            else:
                self.saldo -= valor
                print(f"\033[32m Saque de R$ {valor:,.2f} autorizado.\033[m")
        except:
            print("\033[31mDigite um número válido.\033[m")

    def verSaldo(self):
        print("\033[33m=========================\033[m")
        print(f"\033[34m{"EXTRATO":^25}\033[m")
        print("\033[33m=========================\033[m")
        print(f"\033[34mID:\033[m {self.id:<10}")
        print(f"\033[34mSALDO:\033[m {self.saldo:<10,.2f}")        
        print("\033[33m=========================\033[m")