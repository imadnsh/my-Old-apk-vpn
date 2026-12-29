.class public final Lfr0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ljava/lang/Object;


# instance fields
.field public final a:I

.field public final b:LCO;

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LOM0;->a:LOM0;

    new-instance v1, Lmj0;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, Lmj0;-><init>(I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lfr0;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LCO;

    invoke-direct {v0}, LCO;-><init>()V

    iput-object v0, p0, Lfr0;->b:LCO;

    iget v0, v0, LCO;->a:I

    iput v0, p0, Lfr0;->a:I

    return-void
.end method
