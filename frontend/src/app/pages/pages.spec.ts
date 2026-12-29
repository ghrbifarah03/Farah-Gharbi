import { TestBed } from '@angular/core/testing';
import { Type } from '@angular/core';
import { of } from 'rxjs';
import { EntrepriseService } from '../services/entreprise.service';
import { EquipeService } from '../services/equipe.service';
import { ProjetService } from '../services/projet.service';
import { ProjetDetailleService } from '../services/projet-detaille.service';
import { EntreprisesComponent } from './entreprises/entreprises';
import { EquipesComponent } from './equipes/equipes';
import { ProjetsComponent } from './projets/projets';
import { ProjetsDetaillesComponent } from './projets-detailles/projets-detailles';

const element = {
  id: 1, nom: 'n', adresse: 'a', specialite: 's', sujet: 'x', description: 'd',
  technologie: 't', coutProvisoire: 10, dateDebut: '2026-01-01',
  entreprise: { id: 2, nom: 'e' }, projet: { id: 3 },
};

function fauxService() {
  return {
    getAll: vi.fn(() => of([element])),
    add: vi.fn(() => of(element)),
    update: vi.fn(() => of(element)),
    delete: vi.fn(() => of(undefined)),
  };
}

const pages: [string, Type<any>, Type<any>][] = [
  ['Entreprises', EntreprisesComponent, EntrepriseService],
  ['Equipes', EquipesComponent, EquipeService],
  ['Projets', ProjetsComponent, ProjetService],
  ['Projets détaillés', ProjetsDetaillesComponent, ProjetDetailleService],
];

describe.each(pages)('Page %s', (_nom, composant, serviceType) => {
  let service: ReturnType<typeof fauxService>;
  let page: any;

  beforeEach(async () => {
    service = fauxService();
    TestBed.configureTestingModule({
      imports: [composant],
      providers: [
        EntrepriseService, EquipeService, ProjetService, ProjetDetailleService,
      ].map(t => ({ provide: t, useValue: t === serviceType ? service : fauxService() })),
    });
    const fixture = TestBed.createComponent(composant);
    await fixture.whenStable();
    page = fixture.componentInstance;
  });

  afterEach(() => vi.restoreAllMocks());

  it('charge la liste au démarrage', () => {
    expect(service.getAll).toHaveBeenCalled();
  });

  it('ajoute un élément puis ferme le formulaire', () => {
    page.openAdd();
    page.save();
    expect(service.add).toHaveBeenCalled();
    expect(page.showForm()).toBe(false);
  });

  it('modifie un élément', () => {
    page.edit(element);
    expect(page.editMode()).toBe(true);
    page.update('nom', 'nouveau');
    page.save();
    expect(service.update).toHaveBeenCalled();
  });

  it('supprime seulement après confirmation', () => {
    const confirmation = vi.fn().mockReturnValueOnce(false).mockReturnValue(true);
    vi.stubGlobal('confirm', confirmation);
    page.delete(1);
    expect(service.delete).not.toHaveBeenCalled();
    page.delete(1);
    expect(service.delete).toHaveBeenCalledWith(1);
    vi.unstubAllGlobals();
  });
});
