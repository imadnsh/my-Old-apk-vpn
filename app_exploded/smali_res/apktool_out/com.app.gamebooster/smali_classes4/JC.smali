.class public final LJC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTf1;
.implements LFG;


# static fields
.field public static final b:LTA1;


# instance fields
.field public final a:LfC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LTA1;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LJC;->b:LTA1;

    return-void
.end method

.method public constructor <init>(LfC;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJC;->a:LfC;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Integer;)Ljava/util/List;
    .locals 0

    iget-object p1, p0, LJC;->a:LfC;

    invoke-virtual {p1}, LfC;->E()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge get(LGG;)LFG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1
.end method

.method public final getKey()LGG;
    .locals 1

    sget-object v0, LJC;->b:LTA1;

    return-object v0
.end method

.method public final bridge minusKey(LGG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1
.end method

.method public final bridge plus(LHG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1
.end method
