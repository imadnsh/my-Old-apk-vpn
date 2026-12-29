.class public final LoK0;
.super LFB1;
.source "SourceFile"


# static fields
.field public static final h:LIG;


# instance fields
.field public final f:LCK0;

.field public final g:LH9;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LIG;

    const/16 v1, 0xd

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LIG;-><init>(IB)V

    sput-object v0, LoK0;->h:LIG;

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/16 v0, 0x12

    invoke-direct {p0, v0}, LFB1;-><init>(I)V

    new-instance v0, LCK0;

    invoke-direct {v0, p0}, LCK0;-><init>(LoK0;)V

    iput-object v0, p0, LoK0;->f:LCK0;

    new-instance v0, LH9;

    invoke-direct {v0}, LH9;-><init>()V

    iput-object v0, p0, LoK0;->g:LH9;

    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final g0()LH9;
    .locals 1

    iget-object v0, p0, LoK0;->g:LH9;

    return-object v0
.end method
