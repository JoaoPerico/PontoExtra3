import java.sql.DriverManager

data class Pessoa(
    val id: Int,
    val nome: String,
    val idade: Int
)

fun main() {
    val url = "jdbc:mysql://localhost:3306/teste"
    val user = "root"
    val password = "senha"

    val filtro = "A"  // exemplo de busca

    val conn = DriverManager.getConnection(url, user, password)
    val sql = "SELECT id, nome, idade FROM pessoa WHERE nome LIKE ?"
    val stmt = conn.prepareStatement(sql)

    stmt.setString(1, "%$filtro%")  // filtra qualquer nome que contenha "A"
    val rs = stmt.executeQuery()

    val pessoas = mutableListOf<Pessoa>()

    while (rs.next()) {
        pessoas.add(
            Pessoa(
                id = rs.getInt("id"),
                nome = rs.getString("nome"),
                idade = rs.getInt("idade")
            )
        )
    }

    rs.close()
    stmt.close()
    conn.close()

    // Mostrar resultado
    pessoas.forEach { println(it) }
}

//Rian Rosa Miranda
//Raíssa Bonfim
//Karen Southier
//Caue Goby
//Murilo Vieczorek
//João Vitor Perico
//Bruna Belo
//Jorge Campiol