.class public final LbP1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LSp;

.field public static final e:LSp;


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:I

.field public c:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LZv;

    const/16 v1, 0x3a

    invoke-direct {v0, v1}, LZv;-><init>(C)V

    new-instance v1, LSp;

    new-instance v2, Lty2;

    invoke-direct {v2, v0}, Lty2;-><init>(Ljava/lang/Object;)V

    const/4 v0, 0x0

    sget-object v3, Law;->a:Law;

    const v4, 0x7fffffff

    invoke-direct {v1, v2, v0, v3, v4}, LSp;-><init>(Lty2;ZLYv;I)V

    sput-object v1, LbP1;->d:LSp;

    new-instance v1, LZv;

    const/16 v2, 0x2a

    invoke-direct {v1, v2}, LZv;-><init>(C)V

    new-instance v2, LSp;

    new-instance v5, Lty2;

    invoke-direct {v5, v1}, Lty2;-><init>(Ljava/lang/Object;)V

    invoke-direct {v2, v5, v0, v3, v4}, LSp;-><init>(Lty2;ZLYv;I)V

    sput-object v2, LbP1;->e:LSp;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LbP1;->a:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, LbP1;->b:I

    return-void
.end method
