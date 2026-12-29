.class public abstract synthetic LcX1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LpI1;

.field public static final b:LpI1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LpI1;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LpI1;-><init>(I)V

    sput-object v0, LcX1;->a:LpI1;

    new-instance v0, LpI1;

    invoke-direct {v0, v1}, LpI1;-><init>(I)V

    sput-object v0, LcX1;->b:LpI1;

    return-void
.end method
