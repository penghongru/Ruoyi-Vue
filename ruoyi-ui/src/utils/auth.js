import Cookies from 'js-cookie'

const TokenKey = 'Admin-Token'
const TenantKey="Tenant-Key"

export function getToken() {
  return localStorage.getItem(TokenKey)
}

export function setToken(token) {
  return localStorage.setItem(TokenKey, token)
}

export function removeToken() {
  return localStorage.removeItem(TokenKey)
}
export function getTenant(){
  return localStorage.getItem(TenantKey)
}
export function setTenant(tenantName){
  return localStorage.setItem(TenantKey, encodeURIComponent(tenantName));
}
