export default function PostCard({ post }) {
  return (
    <div className="bg-white dark:bg-gray-800 shadow rounded-xl p-4">
      
      {/* HEADER */}
      <div className="flex items-center gap-3 mb-3">
        <div className="w-10 h-10 bg-gray-300 dark:bg-gray-700 rounded-full"></div>
        <div>
          <h3 className="font-semibold">
            {post.username || "Unknown User"}
          </h3>
          <p className="text-xs text-gray-500">
            {post.createdAt ? new Date(post.createdAt).toLocaleString() : "Just now"}
          </p>
        </div>
      </div>

      {/* CONTENT */}
      <p className="mb-3 dark:text-gray-300">{post.content}</p>

      {/* MEDIA */}
      {post.mediaUrl && (
        <img
          src={post.mediaUrl}
          alt="Post"
          className="rounded-xl w-full max-h-96 object-cover mb-3 shadow"
        />
      )}

      {/* ACTIONS */}
      <div className="flex gap-6 text-gray-600 dark:text-gray-300 mt-2">
        <button className="hover:text-blue-500">👍 Like</button>
        <button className="hover:text-blue-500">💬 Comment</button>
        <button className="hover:text-blue-500">↗ Share</button>
      </div>
    </div>
  );
}
