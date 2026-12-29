.class public abstract LDD;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lp31;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    sget-object v0, LPz;->e:LXI1;

    iget v1, v0, LNz;->c:I

    shl-int/lit8 v2, v1, 0x6

    or-int/2addr v1, v2

    new-instance v2, LAD;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v0, v3}, LCD;-><init>(LNz;LNz;I)V

    iget v3, v0, LNz;->c:I

    sget-object v4, LPz;->x:LId1;

    iget v5, v4, LNz;->c:I

    shl-int/lit8 v5, v5, 0x6

    or-int/2addr v5, v3

    new-instance v6, LCD;

    const/4 v7, 0x0

    invoke-direct {v6, v0, v4, v7}, LCD;-><init>(LNz;LNz;I)V

    iget v8, v4, LNz;->c:I

    shl-int/lit8 v3, v3, 0x6

    or-int/2addr v3, v8

    new-instance v8, LCD;

    invoke-direct {v8, v4, v0, v7}, LCD;-><init>(LNz;LNz;I)V

    sget-object v0, Lxx0;->a:Lp31;

    new-instance v0, Lp31;

    invoke-direct {v0}, Lp31;-><init>()V

    invoke-virtual {v0, v1, v2}, Lp31;->i(ILjava/lang/Object;)V

    invoke-virtual {v0, v5, v6}, Lp31;->i(ILjava/lang/Object;)V

    invoke-virtual {v0, v3, v8}, Lp31;->i(ILjava/lang/Object;)V

    sput-object v0, LDD;->a:Lp31;

    return-void
.end method
