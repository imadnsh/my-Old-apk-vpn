.class public final LPh2;
.super Ldi2;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lei2;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/io/Serializable;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lei2;I[I[Lin2;[I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LPh2;->b:I

    .line 8
    iput-object p1, p0, LPh2;->c:Lei2;

    .line 9
    invoke-direct {p0, p2}, Ldi2;-><init>(I)V

    .line 10
    iput-object p3, p0, LPh2;->d:Ljava/lang/Object;

    .line 11
    iput-object p4, p0, LPh2;->e:Ljava/io/Serializable;

    .line 12
    iput-object p5, p0, LPh2;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lei2;LS92;ILjava/lang/String;LiC1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LPh2;->b:I

    .line 1
    iput-object p1, p0, LPh2;->c:Lei2;

    .line 2
    invoke-direct {p0, p3}, Ldi2;-><init>(I)V

    .line 3
    iput-object p2, p0, LPh2;->d:Ljava/lang/Object;

    .line 4
    iput-object p4, p0, LPh2;->e:Ljava/io/Serializable;

    .line 5
    iput-object p5, p0, LPh2;->f:Ljava/lang/Object;

    .line 6
    const-string p1, "createView"

    .line 7
    invoke-static {p1, p3}, Lth0;->g(Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 5

    iget v0, p0, LPh2;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LPh2;->c:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-object v1, p0, LPh2;->d:Ljava/lang/Object;

    check-cast v1, [I

    iget-object v2, p0, LPh2;->e:Ljava/io/Serializable;

    check-cast v2, [Lin2;

    iget-object v3, p0, LPh2;->f:Ljava/lang/Object;

    check-cast v3, [I

    iget v4, p0, Ldi2;->a:I

    invoke-virtual {v0, v4, v1, v2, v3}, LN61;->manageChildren(I[I[Lin2;[I)V

    return-void

    :pswitch_0
    const-string v0, "createView"

    iget v1, p0, Ldi2;->a:I

    invoke-static {v0, v1}, Lth0;->r(Ljava/lang/String;I)V

    iget-object v0, p0, LPh2;->c:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-object v2, p0, LPh2;->d:Ljava/lang/Object;

    check-cast v2, LS92;

    iget-object v3, p0, LPh2;->e:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/String;

    iget-object v4, p0, LPh2;->f:Ljava/lang/Object;

    check-cast v4, LiC1;

    invoke-virtual {v0, v2, v1, v3, v4}, LN61;->createView(LS92;ILjava/lang/String;LiC1;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
