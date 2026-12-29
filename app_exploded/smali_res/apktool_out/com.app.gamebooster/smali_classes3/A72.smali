.class public abstract LA72;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LOp;

.field public static final b:LOp;

.field public static final c:LOp;

.field public static final d:LOp;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LOp;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LOp;-><init>(LZ81;Z)V

    sput-object v0, LA72;->a:LOp;

    new-instance v0, LOp;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, LOp;-><init>(LZ81;Z)V

    sput-object v0, LA72;->b:LOp;

    new-instance v0, LOp;

    sget-object v1, LZ81;->o:LZ81;

    invoke-direct {v0, v1, v2}, LOp;-><init>(LZ81;Z)V

    sput-object v0, LA72;->c:LOp;

    new-instance v0, LOp;

    invoke-direct {v0, v1, v3}, LOp;-><init>(LZ81;Z)V

    sput-object v0, LA72;->d:LOp;

    return-void
.end method
