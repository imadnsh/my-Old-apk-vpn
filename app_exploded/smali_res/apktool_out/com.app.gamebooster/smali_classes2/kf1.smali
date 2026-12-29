.class public final Lkf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Lkf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lkf1;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Lkf1;->d:Lkf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 2

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LOw;->f(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDx0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget v0, v0, LDx0;->a:I

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-virtual {p1, v1}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lqv;

    if-lez v0, :cond_1

    new-instance v1, LAd1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object p2, v1, LAd1;->c:Ljava/lang/Object;

    iput v0, v1, LAd1;->a:I

    move-object p2, v1

    :cond_1
    if-eqz p5, :cond_2

    new-instance v0, LQz0;

    invoke-direct {v0, p5, p3}, LQz0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {p1, p2, p3, p4, v0}, Lqv;->W(Lyh;LjW1;LuG1;LTf1;)V

    return-void
.end method
