.class public final Lfg2;
.super LFB1;
.source "SourceFile"


# static fields
.field public static final g:Lfg2;

.field public static final h:Lfg2;

.field public static final i:Lfg2;


# instance fields
.field public final synthetic f:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lfg2;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lfg2;-><init>(I)V

    sput-object v0, Lfg2;->g:Lfg2;

    new-instance v0, Lfg2;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lfg2;-><init>(I)V

    sput-object v0, Lfg2;->h:Lfg2;

    new-instance v0, Lfg2;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lfg2;-><init>(I)V

    sput-object v0, Lfg2;->i:Lfg2;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lfg2;->f:I

    const/16 p1, 0x1c

    invoke-direct {p0, p1}, LFB1;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final J0(Lgg2;LxI0;)LaJ1;
    .locals 1

    iget v0, p0, Lfg2;->f:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "state"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lgg2;->c:Lyx;

    invoke-interface {p1, p2}, Lyx;->v(LxI0;)LKU1;

    move-result-object p1

    return-object p1

    :pswitch_0
    const-string v0, "state"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "type"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Should not be called"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    const-string v0, "state"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lgg2;->c:Lyx;

    invoke-interface {p1, p2}, Lyx;->P(LxI0;)LKU1;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
