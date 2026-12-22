public class AlberoBinario<T> {
    private class Nodo {
        private AlberoBinario value;
        private Nodo left;
        private Nodo right;

        public Nodo(AlberoBinario valore) {
            value = valore;
            this.right = null;
            this.left = null;
        }

    }
}