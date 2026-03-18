    package com.tavares.gerenciamentolivros.models;

    import jakarta.persistence.*;

    @Entity(name = "Livro")
    @Table(name = "tb_Livro")

    public class LivroModels {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "titulo_livro", nullable = false)
        private String titulo;

        private String autor;

        @Column(name = "anoPublicacao")
        private int anoPublicacao;

        public LivroModels(){
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public String getAutor() {
            return autor;
        }

        public void setAutor(String autor) {
            this.autor = autor;
        }

        public int getAnoPublicacao() {
            return anoPublicacao;
        }

        public void setAnoPublicacao(int anoPublicacao) {
            this.anoPublicacao = anoPublicacao;
        }
    }
