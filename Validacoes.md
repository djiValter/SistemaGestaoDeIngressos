### Validação de vazio (obrigatório)
Verifica se o campo foi preenchido.

`if (nome.isEmpty()) {
    JOptionPane.showMessageDialog(null, "Nome é obrigatório!");
}`

### Validação de números
Garante que o valor é numérico.

`try {
    int quantidade = Integer.parseInt(txtQuantidade.getText());
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(null, "Quantidade inválida!");
}`

### Validação de intervalo
Garante limites (mínimo e máximo).

`if (quantidade <= 0) {
JOptionPane.showMessageDialog(null, "Quantidade deve ser maior que zero");
}`

### Validação de texto (regras)
Exemplo: nome não pode ter números.

`if (!nome.matches("[a-zA-ZáàâãéèêíóôõúçÁÀÂÃÉÈÍÓÔÕÚÇ ]+")) {
    JOptionPane.showMessageDialog(null, "Nome inválido!");
}`

### Validação de email (Regex)

`if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
    JOptionPane.showMessageDialog(null, "Email inválido!");
}`

### Validação de senha

Exemplo simples:
`if (senha.length() < 6) {
    JOptionPane.showMessageDialog(null, "Senha muito curta!");
}`

Exemplo mais forte:
`if (!senha.matches("^(?=.*[A-Z])(?=.*[0-9]).{6,}$")) {
    JOptionPane.showMessageDialog(null,
        "Senha deve ter 1 número e 1 letra maiúscula!");
}`

### Validação de datas
`try {
    LocalDate data = LocalDate.parse(txtData.getText());
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Data inválida!");
}`

### Validação de duplicados (regra de negócio)
Exemplo: produto já existe.
`if (dao.buscarPorNome(nome) != null) {
    JOptionPane.showMessageDialog(null, "Produto já existe!");
}`

### Como implementar



private boolean validarCampos() {

    String nome = txtNome.getText().trim();
    String qtdStr = txtQuantidade.getText().trim();
    String precoStr = txtPreco.getText().trim();

    if (nome.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nome obrigatório");
        return false;
    }

    int quantidade;
    try {
        quantidade = Integer.parseInt(qtdStr);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Quantidade inválida");
        return false;
    }

    if (quantidade <= 0) {
        JOptionPane.showMessageDialog(this, "Quantidade deve ser maior que zero");
        return false;
    }

    double preco;
    try {
        preco = Double.parseDouble(precoStr);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Preço inválido");
        return false;
    }

    if (preco <= 0) {
        JOptionPane.showMessageDialog(this, "Preço deve ser maior que zero");
        return false;
    }

    return true;
}


### Uso no botão

btnSalvar.addActionListener(e -> {

    if (!validarCampos()) return;

    controller.cadastrarProduto(
        txtNome.getText(),
        txtCategoria.getText(),
        Integer.parseInt(txtQuantidade.getText()),
        Double.parseDouble(txtPreco.getText()),
        txtValidade.getText()
    );
});