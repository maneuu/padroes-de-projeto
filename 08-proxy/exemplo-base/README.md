# Exemplo base - Proxy

O cliente usa a interface `Servico` sem precisar criar o servico real. O proxy
cria o objeto real sob demanda e controla o acesso a sua execucao.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Proxy: preparando acesso ao servico
Servico real executado
```
