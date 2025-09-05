
import React from 'react'
import { NavLink } from 'react-router-dom'


export default function Navbar(){
  return (
    <header>
      <nav>
        <NavLink to="/">Home</NavLink>
        <NavLink to="/admin">Admin</NavLink>
        <NavLink to="/user">User</NavLink>
      </nav>
    </header>
  )
}
