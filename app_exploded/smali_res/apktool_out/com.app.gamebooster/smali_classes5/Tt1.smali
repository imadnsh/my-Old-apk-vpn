.class public final enum LTt1;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lay0;


# static fields
.field public static final enum b:LTt1;

.field public static final enum c:LTt1;

.field public static final enum d:LTt1;

.field public static final enum e:LTt1;

.field public static final enum f:LTt1;

.field public static final synthetic g:[LTt1;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LTt1;

    const-string v1, "CLASS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LTt1;-><init>(Ljava/lang/String;II)V

    sput-object v0, LTt1;->b:LTt1;

    new-instance v1, LTt1;

    const-string v2, "INTERFACE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LTt1;-><init>(Ljava/lang/String;II)V

    sput-object v1, LTt1;->c:LTt1;

    new-instance v2, LTt1;

    const-string v3, "ENUM_CLASS"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LTt1;-><init>(Ljava/lang/String;II)V

    sput-object v2, LTt1;->d:LTt1;

    new-instance v3, LTt1;

    const-string v4, "ENUM_ENTRY"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LTt1;-><init>(Ljava/lang/String;II)V

    new-instance v4, LTt1;

    const-string v5, "ANNOTATION_CLASS"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, LTt1;-><init>(Ljava/lang/String;II)V

    sput-object v4, LTt1;->e:LTt1;

    new-instance v5, LTt1;

    const-string v6, "OBJECT"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, LTt1;-><init>(Ljava/lang/String;II)V

    new-instance v6, LTt1;

    const-string v7, "COMPANION_OBJECT"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, LTt1;-><init>(Ljava/lang/String;II)V

    sput-object v6, LTt1;->f:LTt1;

    filled-new-array/range {v0 .. v6}, [LTt1;

    move-result-object v0

    sput-object v0, LTt1;->g:[LTt1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LTt1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LTt1;
    .locals 1

    const-class v0, LTt1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LTt1;

    return-object p0
.end method

.method public static values()[LTt1;
    .locals 1

    sget-object v0, LTt1;->g:[LTt1;

    invoke-virtual {v0}, [LTt1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LTt1;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    iget v0, p0, LTt1;->a:I

    return v0
.end method
