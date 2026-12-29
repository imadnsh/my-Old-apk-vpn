.class public final Lnf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Lnf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lnf1;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Lnf1;->d:Lnf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    iget p1, p3, LjW1;->t:I

    new-instance p2, Lhq;

    const/4 p5, 0x2

    invoke-direct {p2, p5, p4, p3}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p3, p2, p1}, LjW1;->n(Lkotlin/jvm/functions/Function2;I)V

    return-void
.end method
