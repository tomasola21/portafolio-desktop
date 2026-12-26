import { useEffect, useState } from 'react';
import { invoke } from '@tauri-apps/api/core';

type Product = { id: number; sku: string; nombre: string; stock: number; minimo: number; costo: number };
type Tab = 'dashboard' | 'productos' | 'movimientos' | 'indicadores';
const demo: Product[] = [{ id: 1, sku: 'TOR-001', nombre: 'Tornillo 1/4', stock: 120, minimo: 30, costo: 0.12 }, { id: 2, sku: 'PIN-002', nombre: 'Pintura blanca 1L', stock: 8, minimo: 10, costo: 8.5 }];

export default function App() {
  const [tab, setTab] = useState<Tab>('dashboard');
  const [products, setProducts] = useState<Product[]>(demo);
  useEffect(() => { invoke<Product[]>('listar_productos').then(setProducts).catch(() => undefined); }, []);
  const low = products.filter(p => p.stock <= p.minimo);
  return <main><aside><h1>FERRE<span>STOCK</span></h1><p className="muted">Inventario local</p>{(['dashboard', 'productos', 'movimientos', 'indicadores'] as Tab[]).map(item => <button className={tab === item ? 'active' : ''} onClick={() => setTab(item)} key={item}>{item}</button>)}</aside><section className="content"><header><div><p className="eyebrow">CONTROL DE FERRETERIA</p><h2>{tab === 'dashboard' ? 'Resumen de hoy' : tab[0].toUpperCase() + tab.slice(1)}</h2></div><span className="status">SQLite local</span></header>{tab === 'dashboard' && <Dashboard products={products} low={low} />}{tab === 'productos' && <Products products={products} />}{tab === 'movimientos' && <Movements />}{tab === 'indicadores' && <Indicators products={products} />}</section></main>;
}
function Dashboard({ products, low }: { products: Product[]; low: Product[] }) { return <><div className="cards"><article><small>PRODUCTOS ACTIVOS</small><strong>{products.length}</strong></article><article><small>UNIDADES EN STOCK</small><strong>{products.reduce((n, p) => n + p.stock, 0)}</strong></article><article><small>ALERTAS</small><strong className="warning">{low.length}</strong></article></div><div className="panel"><h3>Alertas de reposicion</h3>{low.length ? low.map(p => <p className="row" key={p.id}><b>{p.nombre}</b><span>{p.stock} / minimo {p.minimo}</span></p>) : <p>No hay productos bajo minimo.</p>}</div></>; }
function Products({ products }: { products: Product[] }) { return <div className="panel"><h3>Catalogo</h3><table><thead><tr><th>SKU</th><th>Producto</th><th>Stock</th><th>Costo</th></tr></thead><tbody>{products.map(p => <tr key={p.id}><td>{p.sku}</td><td>{p.nombre}</td><td>{p.stock}</td><td>${p.costo.toFixed(2)}</td></tr>)}</tbody></table></div>; }
function Movements() { return <div className="panel"><h3>Ultimos movimientos</h3><p className="row"><b>Entrada de tornillos</b><span className="positive">+50 unidades · hoy</span></p><p className="row"><b>Salida de pintura</b><span className="negative">-2 unidades · ayer</span></p><p className="muted">El alta de movimientos se conecta al comando `registrar_movimiento` del backend.</p></div>; }
function Indicators({ products }: { products: Product[] }) { const value = products.reduce((n, p) => n + p.stock * p.costo, 0); return <div className="panel"><h3>Indicadores</h3><div className="metric"><span>Valor del inventario a costo</span><strong>${value.toFixed(2)}</strong></div><div className="metric"><span>Promedio de unidades por producto</span><strong>{(products.reduce((n, p) => n + p.stock, 0) / products.length).toFixed(1)}</strong></div></div>; }
