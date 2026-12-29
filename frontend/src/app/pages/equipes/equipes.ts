import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CrudPage } from '../crud-page';
import { EquipeService } from '../../services/equipe.service';
import { EntrepriseService } from '../../services/entreprise.service';
import { Equipe } from '../../models/equipe.model';
import { Entreprise } from '../../models/entreprise.model';

@Component({
  selector: 'app-equipes',
  imports: [FormsModule],
  templateUrl: './equipes.html',
  styleUrl: './equipes.css'
})
export class EquipesComponent extends CrudPage<Equipe> {
  private relationService = inject(EntrepriseService);

  equipes = this.items;
  entreprises = signal<Entreprise[]>([]);
  selectedEntrepriseId = signal<number | null>(null);

  constructor() {
    super(inject(EquipeService), () => ({ nom: '', specialite: '' }), 'Supprimer cette équipe ?');
  }

  override ngOnInit() {
    super.ngOnInit();
    this.relationService.getAll().subscribe(data => this.entreprises.set(data));
  }

  override openAdd() {
    super.openAdd();
    this.selectedEntrepriseId.set(null);
  }

  override edit(item: Equipe) {
    super.edit(item);
    this.selectedEntrepriseId.set(item.entreprise?.id ?? null);
  }

  protected override payload(): Equipe {
    const id = this.selectedEntrepriseId();
    return { ...this.current(), entreprise: id ? { id } : undefined };
  }
}
