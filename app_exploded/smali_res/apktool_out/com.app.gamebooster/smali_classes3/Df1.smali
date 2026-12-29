.class public final LDf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LDf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LDf1;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LS80;-><init>(III)V

    sput-object v0, LDf1;->d:LDf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    iget p1, p3, LjW1;->t:I

    new-instance p2, Lca;

    const/4 p5, 0x1

    invoke-direct {p2, p4, p5}, Lca;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p3, p2, p1}, LjW1;->n(Lkotlin/jvm/functions/Function2;I)V

    invoke-virtual {p3}, LjW1;->H()Z

    return-void
.end method
