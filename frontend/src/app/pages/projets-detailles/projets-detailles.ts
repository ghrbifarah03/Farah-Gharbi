import { Component, inject, signal } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CrudPage } from '../crud-page';
import { ProjetDetailleService } from '../../services/projet-detaille.service';
import { ProjetService } from '../../services/projet.service';
import { ProjetDetaille } from '../../models/projet-detaille.model';
import { Projet } from '../../models/projet.model';

@Component({
  selector: 'app-projets-detailles',
  imports: [FormsModule, DecimalPipe],
  templateUrl: './projets-detailles.html',
  styleUrl: './projets-detailles.css'
})
export class ProjetsDetaillesComponent extends CrudPage<ProjetDetaille> {
  private relationService = inject(ProjetService);

  projetsDetailles = this.items;
  projets = signal<Projet[]>([]);
  selectedProjetId = signal<number | null>(null);

  constructor() {
    super(inject(ProjetDetailleService), () => ({ description: '', technologie: '', coutProvisoire: 0, dateDebut: '' }), 'Supprimer ce projet détaillé ?');
  }

  override ngOnInit() {
    super.ngOnInit();
    this.relationService.getAll().subscribe(data => this.projets.set(data));
  }

  override openAdd() {
    super.openAdd();
    this.selectedProjetId.set(null);
  }

  override edit(item: ProjetDetaille) {
    super.edit(item);
    this.selectedProjetId.set(item.projet?.id ?? null);
  }

  protected override payload(): ProjetDetaille {
    const id = this.selectedProjetId();
    return { ...this.current(), projet: id ? { id } : undefined };
  }
}
