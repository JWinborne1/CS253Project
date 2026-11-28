package ATLASPROJECT;

interface RankedSequence<E> {
    public E elementAtRank(int r);

    public void replaceAtRank(int r, E e);

    public void insertAtRank(int r, E e);

    public void deleteAtRank(int r);

    public int getSize();

    public boolean isEmpty();
}
