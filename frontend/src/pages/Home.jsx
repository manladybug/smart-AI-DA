import React, { useState, useEffect, useContext } from 'react';
import { conversationAPI, messageAPI, agentAPI } from '../services/api';
import AuthContext from '../context/AuthContext.jsx';
import { useNavigate } from 'react-router-dom';

const Home = () => {
  const [conversations, setConversations] = useState([]);
  const [messages, setMessages] = useState([]);
  const [agents, setAgents] = useState([]);
  const [selectedConversation, setSelectedConversation] = useState(null);
  const [newMessage, setNewMessage] = useState('');
  const [newConversation, setNewConversation] = useState('');
  const [selectedAgent, setSelectedAgent] = useState(null);
  const [showNewConversationModal, setShowNewConversationModal] = useState(false);
  const { user, logout } = useContext(AuthContext);
  const navigate = useNavigate();

  useEffect(() => {
    if (!user) {
      navigate('/login');
      return;
    }
    loadConversations();
    loadAgents();
  }, [user, navigate]);

  const loadConversations = async () => {
    try {
      const response = await conversationAPI.getAll();
      setConversations(response.data);
    } catch (err) {
      console.error('Failed to load conversations:', err);
    }
  };

  const loadAgents = async () => {
    try {
      const response = await agentAPI.getAll();
      setAgents(response.data);
    } catch (err) {
      console.error('Failed to load agents:', err);
    }
  };

  const loadMessages = async (conversationId) => {
    try {
      const response = await messageAPI.getByConversation(conversationId);
      setMessages(response.data);
    } catch (err) {
      console.error('Failed to load messages:', err);
    }
  };

  const handleConversationSelect = (conversation) => {
    setSelectedConversation(conversation);
    loadMessages(conversation.id);
  };

  const handleSendMessage = async () => {
    if (!newMessage.trim() || !selectedConversation) return;

    try {
      const message = {
        content: newMessage,
        role: 'user',
        conversation: { id: selectedConversation.id }
      };
      await messageAPI.create(message);
      setNewMessage('');
      loadMessages(selectedConversation.id);
    } catch (err) {
      console.error('Failed to send message:', err);
    }
  };

  const handleCreateConversation = async () => {
    if (!newConversation.trim() || !selectedAgent) return;

    try {
      const conversation = {
        title: newConversation,
        agent: { id: selectedAgent.id }
      };
      const response = await conversationAPI.create(conversation);
      setConversations([...conversations, response.data]);
      setShowNewConversationModal(false);
      setNewConversation('');
      setSelectedAgent(null);
    } catch (err) {
      console.error('Failed to create conversation:', err);
    }
  };

  const handleDeleteConversation = async (conversationId) => {
    try {
      await conversationAPI.delete(conversationId);
      setConversations(conversations.filter(c => c.id !== conversationId));
      if (selectedConversation && selectedConversation.id === conversationId) {
        setSelectedConversation(null);
        setMessages([]);
      }
    } catch (err) {
      console.error('Failed to delete conversation:', err);
    }
  };

  return (
    <div className="min-h-screen flex flex-col bg-gray-100">
      {/* Header */}
      <header className="bg-blue-600 text-white p-4 flex justify-between items-center">
        <h1 className="text-2xl font-bold">Smart AI DA</h1>
        <div className="flex items-center gap-4">
          <span>Welcome, {user?.username}</span>
          <button
            onClick={logout}
            className="bg-red-500 px-4 py-2 rounded-md hover:bg-red-600"
          >
            Logout
          </button>
        </div>
      </header>

      {/* Main Content */}
      <div className="flex flex-1 overflow-hidden">
        {/* Conversations Sidebar */}
        <div className="w-80 bg-white border-r border-gray-200 flex flex-col">
          <div className="p-4 border-b border-gray-200">
            <button
              onClick={() => setShowNewConversationModal(true)}
              className="w-full bg-blue-500 text-white py-2 rounded-md hover:bg-blue-600"
            >
              New Conversation
            </button>
          </div>
          <div className="flex-1 overflow-y-auto">
            {conversations.map(conversation => (
              <div
                key={conversation.id}
                onClick={() => handleConversationSelect(conversation)}
                className={`p-4 border-b border-gray-200 cursor-pointer ${selectedConversation?.id === conversation.id ? 'bg-blue-50' : ''}`}
              >
                <div className="flex justify-between items-start">
                  <h3 className="font-medium">{conversation.title}</h3>
                  <button
                    onClick={(e) => {
                      e.stopPropagation();
                      handleDeleteConversation(conversation.id);
                    }}
                    className="text-red-500 hover:text-red-700"
                  >
                    ×
                  </button>
                </div>
                <p className="text-sm text-gray-500">{conversation.agent?.name}</p>
                <p className="text-sm text-gray-500 mt-1">
                  {new Date(conversation.updatedAt).toLocaleString()}
                </p>
              </div>
            ))}
          </div>
        </div>

        {/* Messages Area */}
        <div className="flex-1 flex flex-col">
          {selectedConversation ? (
            <>
              <div className="p-4 border-b border-gray-200 bg-white">
                <h2 className="text-xl font-bold">{selectedConversation.title}</h2>
                <p className="text-sm text-gray-500">{selectedConversation.agent?.name}</p>
              </div>
              <div className="flex-1 overflow-y-auto p-4">
                {messages.map(message => (
                  <div
                    key={message.id}
                    className={`mb-4 ${message.role === 'user' ? 'flex justify-end' : 'flex'}`}
                  >
                    <div
                      className={`max-w-md p-3 rounded-lg ${message.role === 'user' ? 'bg-blue-100' : 'bg-gray-100'}`}
                    >
                      <p>{message.content}</p>
                      <p className="text-xs text-gray-500 mt-1">
                        {new Date(message.createdAt).toLocaleTimeString()}
                      </p>
                    </div>
                  </div>
                ))}
              </div>
              <div className="p-4 border-t border-gray-200 bg-white">
                <div className="flex">
                  <input
                    type="text"
                    value={newMessage}
                    onChange={(e) => setNewMessage(e.target.value)}
                    onKeyPress={(e) => e.key === 'Enter' && handleSendMessage()}
                    className="flex-1 px-4 py-2 border rounded-l-md focus:outline-none focus:ring-2 focus:ring-blue-500"
                    placeholder="Type a message..."
                  />
                  <button
                    onClick={handleSendMessage}
                    className="bg-blue-500 text-white px-4 py-2 rounded-r-md hover:bg-blue-600"
                  >
                    Send
                  </button>
                </div>
              </div>
            </>
          ) : (
            <div className="flex-1 flex items-center justify-center text-gray-500">
              <p>Select a conversation or create a new one</p>
            </div>
          )}
        </div>
      </div>

      {/* New Conversation Modal */}
      {showNewConversationModal && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white p-6 rounded-lg w-96">
            <h3 className="text-xl font-bold mb-4">New Conversation</h3>
            <div className="mb-4">
              <label className="block text-gray-700 mb-2">Title</label>
              <input
                type="text"
                value={newConversation}
                onChange={(e) => setNewConversation(e.target.value)}
                className="w-full px-4 py-2 border rounded-md focus:outline-none focus:ring-2 focus:ring-blue-500"
                placeholder="Enter conversation title"
              />
            </div>
            <div className="mb-6">
              <label className="block text-gray-700 mb-2">Agent</label>
              <select
                value={selectedAgent?.id || ''}
                onChange={(e) => setSelectedAgent(agents.find(a => a.id === parseInt(e.target.value)))}
                className="w-full px-4 py-2 border rounded-md focus:outline-none focus:ring-2 focus:ring-blue-500"
              >
                <option value="">Select an agent</option>
                {agents.map(agent => (
                  <option key={agent.id} value={agent.id}>
                    {agent.name}
                  </option>
                ))}
              </select>
            </div>
            <div className="flex gap-4">
              <button
                onClick={() => setShowNewConversationModal(false)}
                className="flex-1 bg-gray-200 text-gray-800 py-2 rounded-md hover:bg-gray-300"
              >
                Cancel
              </button>
              <button
                onClick={handleCreateConversation}
                className="flex-1 bg-blue-500 text-white py-2 rounded-md hover:bg-blue-600"
              >
                Create
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default Home;