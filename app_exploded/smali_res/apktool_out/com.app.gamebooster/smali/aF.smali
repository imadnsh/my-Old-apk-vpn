.class public final LaF;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LTA1;

.field public static final b:LwN;

.field public static final c:Lbz2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LTA1;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LaF;->a:LTA1;

    new-instance v0, LwN;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LwN;-><init>(I)V

    sput-object v0, LaF;->b:LwN;

    new-instance v0, Lbz2;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    sput-object v0, LaF;->c:Lbz2;

    return-void
.end method
