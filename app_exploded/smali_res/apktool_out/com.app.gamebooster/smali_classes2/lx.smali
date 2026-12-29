.class public final enum Llx;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Llx;

.field public static final enum c:Llx;

.field public static final synthetic d:[Llx;

.field public static final synthetic e:Lv10;


# instance fields
.field public final a:Lw2;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Llx;

    const-string v1, "CLASS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Llx;-><init>(Ljava/lang/String;II)V

    new-instance v1, Llx;

    const-string v2, "INTERFACE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Llx;-><init>(Ljava/lang/String;II)V

    new-instance v2, Llx;

    const-string v3, "ENUM_CLASS"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Llx;-><init>(Ljava/lang/String;II)V

    new-instance v3, Llx;

    const-string v4, "ENUM_ENTRY"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Llx;-><init>(Ljava/lang/String;II)V

    new-instance v4, Llx;

    const-string v5, "ANNOTATION_CLASS"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, Llx;-><init>(Ljava/lang/String;II)V

    new-instance v5, Llx;

    const-string v6, "OBJECT"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, Llx;-><init>(Ljava/lang/String;II)V

    sput-object v5, Llx;->b:Llx;

    new-instance v6, Llx;

    const-string v7, "COMPANION_OBJECT"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, Llx;-><init>(Ljava/lang/String;II)V

    sput-object v6, Llx;->c:Llx;

    filled-new-array/range {v0 .. v6}, [Llx;

    move-result-object v0

    sput-object v0, Llx;->d:[Llx;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Llx;->e:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 1

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance p1, Lw2;

    sget-object p2, LT80;->f:LR80;

    const-string v0, "CLASS_KIND"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2, p3}, Lw2;-><init>(LS80;I)V

    iput-object p1, p0, Llx;->a:Lw2;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Llx;
    .locals 1

    const-class v0, Llx;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llx;

    return-object p0
.end method

.method public static values()[Llx;
    .locals 1

    sget-object v0, Llx;->d:[Llx;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llx;

    return-object v0
.end method
