.class public abstract LDB;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwB;

.field public static final b:LwB;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Lh3;->k:Lh3;

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, 0x54f53ce4

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LDB;->a:LwB;

    sget-object v0, Lh3;->l:Lh3;

    new-instance v1, LwB;

    const v3, -0x464974a5

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LDB;->b:LwB;

    return-void
.end method
