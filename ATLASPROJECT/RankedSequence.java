package ATLASPROJECT;

interface RankedSequence<E> {
    public void add(E e);

    public E elementAtRank(int r);

    public void replaceAtRank(int r, E e);

    public void insertAtRank(int r, E e);

    public void deleteAtRank(int r);

    public int getSize();

    public boolean isEmpty();
}
