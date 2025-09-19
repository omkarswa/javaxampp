import { Link } from 'react-router-dom'


const HomePage = () => {
return (
<div className="p-8">
<div className="bg-gray-900 text-white rounded-xl shadow-lg p-8 mb-8">
<h1 className="text-4xl font-bold mb-2">🚀 Omkar Tech Solutions</h1>
<p className="text-gray-300 text-lg">Building smart solutions for HR, IT, and Finance with modern tech.</p>


<div className="mt-6">
<Link to="/employees" className="inline-block bg-blue-600 px-4 py-2 rounded-lg text-white hover:bg-blue-700">View All Employees</Link>
</div>
</div>


<div className="grid md:grid-cols-2 gap-6">
<div className="bg-white shadow-md rounded-xl p-6">
<h2 className="text-xl font-bold text-gray-800 mb-3">🏢 About Us</h2>
<p className="text-gray-600 leading-relaxed">Omkar Tech Solutions is a leading IT services company focused on building enterprise-level HR, Payroll, and Employee Management systems.</p>
</div>


<div className="bg-white shadow-md rounded-xl p-6">
<h2 className="text-xl font-bold text-gray-800 mb-3">🌍 Mission</h2>
<p className="text-gray-600 leading-relaxed">Our mission is to empower businesses by providing scalable, secure, and user-friendly platforms.</p>
</div>
</div>
</div>
)
}


export default HomePage