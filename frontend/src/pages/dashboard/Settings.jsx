import { useState, useEffect } from "react";

import { useDeveloperData } from "../../hooks/useDeveloperData";
import { useAuth } from "../../hooks/useAuth";

import { updateProfile } from "../../services/dashboardService";

import LoadingSkeleton from "../../components/dashboard/LoadingSkeleton";

import "../../styles/settings.css";

export default function Settings() {

    const { email } = useAuth();
    const data = useDeveloperData(email);

    const [form, setForm] = useState({
        name: "",
        email: "",
        githubUsername: "",
        leetcodeUsername: "",
        codeforcesHandle: "",
        targetRole: ""
    });

    const [saveMessage, setSaveMessage] = useState(null);
    const [saving, setSaving] = useState(false);

    useEffect(() => {

        if (data.profile) {

            setForm({
                name: data.profile.name || "",
                email: data.profile.email || "",
                githubUsername: data.profile.githubUsername || "",
                leetcodeUsername: data.profile.leetcodeUsername || "",
                codeforcesHandle: data.profile.codeforcesHandle || "",
                targetRole: data.profile.targetRole || ""
            });

        }

    }, [data.profile]);

    if (data.loading) {
        return <LoadingSkeleton />;
    }

    if (data.error) {

        return (
            <div className="dashboard-page">
                <p className="dashboard-error">
                    {data.error}
                </p>
            </div>
        );

    }

    if (!data.profile) {

        return (
            <div className="dashboard-page">
                <p>No profile data available.</p>
            </div>
        );

    }

    async function handleSave() {

        setSaving(true);
        setSaveMessage(null);

        try {

            await updateProfile(email, form);

            await data.reload();

            setSaveMessage("✅ Profile updated successfully.");

        } catch (error) {

            console.error(error);

            setSaveMessage("❌ Failed to update profile.");

        } finally {

            setSaving(false);

        }

    }

    const fields = [

        {
            label: "Full Name",
            key: "name"
        },

        {
            label: "Email Address",
            key: "email",
            disabled: true
        },

        {
            label: "GitHub Username",
            key: "githubUsername"
        },

        {
            label: "LeetCode Username",
            key: "leetcodeUsername"
        },

        {
            label: "Codeforces Handle",
            key: "codeforcesHandle"
        },

        {
            label: "Target Role",
            key: "targetRole"
        }

    ];

return (
    <div className="dashboard-page settings-page">

        <div className="settings-header">

            <div>
                <h1>Settings</h1>
                <p>
                    Manage your developer profile and coding platform accounts.
                </p>
            </div>

            <div className="settings-avatar">
                {form.name
                    ? form.name
                          .split(" ")
                          .map((word) => word[0])
                          .join("")
                          .substring(0, 2)
                          .toUpperCase()
                    : "U"}
            </div>

        </div>

        <div className="settings-grid">

            {/* Profile */}

            <div className="settings-card">

                <h2>👤 Profile Information</h2>

                {fields.slice(0, 2).map((field) => (

                    <div
                        key={field.key}
                        className="settings-field"
                    >

                        <label>{field.label}</label>

                        <input
                            value={form[field.key]}
                            disabled={field.disabled || saving}
                            onChange={(e) =>
                                setForm((prev) => ({
                                    ...prev,
                                    [field.key]: e.target.value
                                }))
                            }
                        />

                    </div>

                ))}

            </div>

            {/* Coding */}

            <div className="settings-profile-card">

    <div className="settings-profile-avatar">

        {
            form.name
                ? form.name
                    .split(" ")
                    .map(word => word[0])
                    .join("")
                    .substring(0, 2)
                    .toUpperCase()
                : "U"
        }

    </div>

    <h2>{form.name || "Developer"}</h2>

    <p>{form.email}</p>

    <span className="settings-role">

        {form.targetRole || "No Target Role"}

    </span>

    <div className="settings-divider"></div>

    <div className="settings-progress">

        <div className="settings-progress-header">

            <span>Profile Completion</span>

            <span>85%</span>

        </div>

        <div className="settings-progress-bar">

            <div
                className="settings-progress-fill"
                style={{ width: "85%" }}
            />

        </div>

    </div>

</div>

            <div className="settings-card">

                <h2>💻 Coding Platforms</h2>

                {fields.slice(2, 5).map((field) => (

                    <div
                        key={field.key}
                        className="settings-field"
                    >

                        <label>{field.label}</label>

                        <input
                            value={form[field.key]}
                            disabled={saving}
                            onChange={(e) =>
                                setForm((prev) => ({
                                    ...prev,
                                    [field.key]: e.target.value
                                }))
                            }
                        />

                    </div>

                ))}

            </div>

            {/* Career */}

            <div className="settings-card settings-card--full">

                <h2>🎯 Career</h2>

                <div className="settings-field">

                    <label>Target Role</label>

                    <select
                        value={form.targetRole}
                        disabled={saving}
                        onChange={(e) =>
                            setForm((prev) => ({
                                ...prev,
                                targetRole: e.target.value
                            }))
                        }
                    >

                        <option>Java Full Stack Developer</option>
                        <option>Backend Developer</option>
                        <option>Frontend Developer</option>
                        <option>Software Engineer</option>
                        <option>DevOps Engineer</option>
                        <option>AI Engineer</option>

                    </select>

                </div>

            </div>

        </div>

        <div className="settings-actions">

            <button
                className="settings-save-button"
                disabled={saving}
                onClick={handleSave}
            >

                {saving ? "Saving..." : "💾 Save Changes"}

            </button>

            {saveMessage && (

                <p className="settings-save-message">

                    {saveMessage}

                </p>

            )}

        </div>

    </div>
);
}