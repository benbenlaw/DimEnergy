package com.benbenlaw.dimenergy.storage;

import edivad.dimstorage.api.AbstractDimStorage;
import edivad.dimstorage.api.Frequency;
import edivad.dimstorage.manager.DimStorageManager;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.SnapshotJournal;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class DimEnergyStorage extends AbstractDimStorage implements EnergyHandler {

    private int energy;

    // Rolls the energy back if the transaction that changed it is aborted (e.g. a cable simulating a transfer)
    private final SnapshotJournal<Integer> journal = new SnapshotJournal<>() {
        @Override
        protected Integer createSnapshot() {
            return energy;
        }

        @Override
        protected void revertToSnapshot(Integer snapshot) {
            energy = snapshot;
        }

        @Override
        protected void onRootCommit(Integer originalState) {
            setDirty();
        }
    };

    public DimEnergyStorage(DimStorageManager manager, Frequency freq) {
        super(manager, freq);
        this.energy = 0;
    }

    @Override
    public void clearStorage() {
        energy = 0;
    }


    @Override
    public void serialize(ValueOutput output) {
        output.putInt("energy", this.energy);
    }

    @Override
    public void deserialize(ValueInput input) {
        this.energy = input.getIntOr("energy", 0);
    }

    @Override
    public String type() {
        return "energy";
    }

    @Override
    public long getAmountAsLong() {
        return this.energy;
    }

    @Override
    public long getCapacityAsLong() {
        return 10000000;
    }

    @Override
    public int insert(int amount, TransactionContext transaction) {
        int space = (int) (getCapacityAsLong() - this.energy);
        int accepted = Math.min(amount, space);

        if (accepted > 0) {
            this.journal.updateSnapshots(transaction);
            this.energy += accepted;
        }

        return accepted;
    }

    @Override
    public int extract(int amount, TransactionContext transaction) {
        int extracted = Math.min(amount, this.energy);

        if (extracted <= 0) return 0;

        this.journal.updateSnapshots(transaction);
        this.energy -= extracted;

        return extracted;
    }

    public int getEnergy() {
        return this.energy;
    }
}