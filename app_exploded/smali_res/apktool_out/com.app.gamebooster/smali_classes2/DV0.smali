.class public final LDV0;
.super LFV0;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LwE0;


# instance fields
.field public final synthetic e:I


# direct methods
.method public constructor <init>(LGV0;I)V
    .locals 0

    iput p2, p0, LDV0;->e:I

    const-string p2, "map"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFV0;->d:Ljava/lang/Object;

    const/4 p2, -0x1

    iput p2, p0, LFV0;->b:I

    iget p1, p1, LGV0;->h:I

    iput p1, p0, LFV0;->c:I

    invoke-virtual {p0}, LFV0;->e()V

    return-void
.end method


# virtual methods
.method public final next()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LDV0;->e:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LFV0;->b()V

    iget v0, p0, LFV0;->a:I

    iget-object v1, p0, LFV0;->d:Ljava/lang/Object;

    check-cast v1, LGV0;

    iget v2, v1, LGV0;->f:I

    if-ge v0, v2, :cond_0

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LFV0;->a:I

    iput v0, p0, LFV0;->b:I

    iget-object v0, v1, LGV0;->b:[Ljava/lang/Object;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v1, p0, LFV0;->b:I

    aget-object v0, v0, v1

    invoke-virtual {p0}, LFV0;->e()V

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, LFV0;->b()V

    iget v0, p0, LFV0;->a:I

    iget-object v1, p0, LFV0;->d:Ljava/lang/Object;

    check-cast v1, LGV0;

    iget v2, v1, LGV0;->f:I

    if-ge v0, v2, :cond_1

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LFV0;->a:I

    iput v0, p0, LFV0;->b:I

    iget-object v1, v1, LGV0;->a:[Ljava/lang/Object;

    aget-object v0, v1, v0

    invoke-virtual {p0}, LFV0;->e()V

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_1
    invoke-virtual {p0}, LFV0;->b()V

    iget v0, p0, LFV0;->a:I

    iget-object v1, p0, LFV0;->d:Ljava/lang/Object;

    check-cast v1, LGV0;

    iget v2, v1, LGV0;->f:I

    if-ge v0, v2, :cond_2

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LFV0;->a:I

    iput v0, p0, LFV0;->b:I

    new-instance v2, LEV0;

    invoke-direct {v2, v1, v0}, LEV0;-><init>(LGV0;I)V

    invoke-virtual {p0}, LFV0;->e()V

    return-object v2

    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
