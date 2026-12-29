.class public abstract LGP1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lmd;

.field public static final b:Lnf2;

.field public static final c:J

.field public static final d:LMY1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lmd;

    const/high16 v1, 0x7fc00000    # Float.NaN

    invoke-direct {v0, v1, v1}, Lmd;-><init>(FF)V

    sput-object v0, LGP1;->a:Lmd;

    new-instance v0, LNL1;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, LNL1;-><init>(I)V

    new-instance v1, LNL1;

    const/16 v2, 0x10

    invoke-direct {v1, v2}, LNL1;-><init>(I)V

    new-instance v2, Lnf2;

    invoke-direct {v2, v0, v1}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    sput-object v2, LGP1;->b:Lnf2;

    const v0, 0x3c23d70a    # 0.01f

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    const/16 v0, 0x20

    shl-long v0, v1, v0

    const-wide v5, 0xffffffffL

    and-long v2, v3, v5

    or-long/2addr v0, v2

    sput-wide v0, LGP1;->c:J

    new-instance v2, LMY1;

    new-instance v3, Lsd1;

    invoke-direct {v3, v0, v1}, Lsd1;-><init>(J)V

    const/4 v0, 0x3

    invoke-direct {v2, v3, v0}, LMY1;-><init>(Ljava/lang/Object;I)V

    sput-object v2, LGP1;->d:LMY1;

    return-void
.end method
