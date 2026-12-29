.class public abstract LxT1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/LinkedHashSet;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    sput-object v0, LxT1;->a:Ljava/util/LinkedHashSet;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;)LuT1;
    .locals 8

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sharedPreferencesName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keysToMigrate"

    sget-object v1, LxT1;->a:Ljava/util/LinkedHashSet;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LuT1;

    new-instance v6, LwT1;

    const/4 v0, 0x0

    invoke-direct {v6, v1, v0}, LwT1;-><init>(Ljava/util/Set;LyF;)V

    new-instance v7, LvT1;

    const/4 v1, 0x3

    invoke-direct {v7, v1, v0}, LP32;-><init>(ILyF;)V

    sget-object v5, LyT1;->a:Ljava/util/LinkedHashSet;

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v2 .. v7}, LuT1;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;LwT1;LvT1;)V

    return-object v2
.end method
