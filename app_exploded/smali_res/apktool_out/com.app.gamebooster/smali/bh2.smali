.class public final Lbh2;
.super Lki;
.source "SourceFile"


# instance fields
.field public final c:LtI0;


# direct methods
.method public constructor <init>(Ljava/util/List;LtI0;)V
    .locals 2

    new-instance v0, LJ72;

    const/4 v1, 0x2

    invoke-direct {v0, p2, v1}, LJ72;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p0, p1, v0}, Lki;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    iput-object p2, p0, Lbh2;->c:LtI0;

    return-void
.end method
